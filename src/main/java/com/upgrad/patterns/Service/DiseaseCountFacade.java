package com.upgrad.patterns.Service;

import com.upgrad.patterns.Constants.SourceType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service
public class DiseaseCountFacade {

    private Logger logger = LoggerFactory.getLogger(DiseaseCountFacade.class); // to log all events info

    private IndiaDiseaseStatFactory diseaseFactory;

    @Autowired
    public DiseaseCountFacade(IndiaDiseaseStatFactory diseaseFactory)
    {
        this.diseaseFactory = diseaseFactory;
    }

    
    public Object getDiseaseShCount() {
        logger.info("Processing disease data request for source: DiseaseSh");
        try {
            Object response = diseaseFactory.GetInstance(SourceType.DiseaseSh).GetActiveCount();
            return response;
        } catch (Exception e) {
            logger.error("Error fetching DiseaseSh count", e);
            return "Error fetching DiseaseSh count: " + e.getMessage();
        }
    }

    public Object getJohnHopkinCount() {
        logger.info("Processing disease data request for source: JohnHopkins");
        try {
            Object response = diseaseFactory.GetInstance(SourceType.JohnHopkins).GetActiveCount();
            return response;
        } catch (Exception e) {
            logger.error("Error fetching JohnHopkins count", e);
            return "Error fetching JohnHopkins count: " + e.getMessage();
        }
    }
    


    public Object getInfectedRatio(String sourceType) throws IllegalArgumentException {
        logger.info("Calculating infected ratio for source: " + sourceType);
        try {
            Float population = 900000000F;
            SourceType sourceEnum = SourceType.valueOf(sourceType);
            Float active = Float.valueOf(diseaseFactory.GetInstance(sourceEnum).GetActiveCount());
            Float percent = Float.valueOf((active / population));
            return String.format("%.3f", percent * 100);
        }
        catch (Exception e) {
            String message = String.format("Invalid source type specified. Available source type (%s, %s)", SourceType.DiseaseSh, SourceType.JohnHopkins);
            throw new IllegalArgumentException(message);
        }
    }
}
