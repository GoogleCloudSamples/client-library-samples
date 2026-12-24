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

package com.google.cloud.contactcenterinsights.v1;

// [START contactcenterinsights_v1_contactcenterinsights_qascorecard_update]
import com.google.api.gax.rpc.ApiException;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateQaScorecard {

  public static void main(String[] args) {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String qaScorecardId = "example-qa_scorecard_id";
    updateQaScorecard(projectId, locationId, qaScorecardId);
  }

  public static void updateQaScorecard(
      String projectId, String locationId, String qaScorecardId) {
    try (ContactCenterInsightsClient client = ContactCenterInsightsClient.create()) {
      QaScorecard qaScorecard =
          QaScorecard.newBuilder()
              .setName(QaScorecardName.of(projectId, locationId, qaScorecardId).toString())
              .setDescription("Updated description for the QA scorecard")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      QaScorecard response = client.updateQaScorecard(qaScorecard, updateMask);
      System.out.println("Updated QA scorecard: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateQaScorecard request failed for scorecard "
              + qaScorecardId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create ContactCenterInsightsClient: " + e.getMessage());
    }
  }
}
// [END contactcenterinsights_v1_contactcenterinsights_qascorecard_update]