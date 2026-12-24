// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.retail.v2alpha;

// [START retail_v2alpha_predictionservice_predict]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2alpha.PredictRequest;
import com.google.cloud.retail.v2alpha.PredictResponse;
import com.google.cloud.retail.v2alpha.PredictionServiceClient;
import com.google.cloud.retail.v2alpha.UserEvent;
import java.io.IOException;

public class Predict {

  public static void main(String[] args) throws Exception {
    String placementId = "example-placement_id";
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    predict(placementId, projectId, locationId, catalogId);
  }

  public static void predict(
      String placementId, String projectId, String locationId, String catalogId) throws Exception {
    try (PredictionServiceClient client = PredictionServiceClient.create()) {
      UserEvent userEvent =
          UserEvent.newBuilder()
              .setEventType("home-page-view")
              .setVisitorId("example-visitor-id")
              .build();
      String placement =
          String.format(
              "projects/%s/locations/%s/catalogs/%s/placements/%s",
              projectId, locationId, catalogId, placementId);

      PredictRequest request =
          PredictRequest.newBuilder()
              .setPlacement(placement)
              .setUserEvent(userEvent)
              .build();

      PredictResponse response = client.predict(request);
      for (PredictResponse.PredictionResult result : response.getResultsList()) {
        System.out.println("Result ID: " + result.getId());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: Predict request failed for placement "
              + placementId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2alpha_predictionservice_predict]