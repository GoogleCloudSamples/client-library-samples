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

package com.google.cloud.discoveryengine.v1beta;

// [START discoveryengine_v1beta_samplequerysetservice_samplequeryset_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.discoveryengine.v1beta.SampleQuerySet;
import com.google.cloud.discoveryengine.v1beta.SampleQuerySetName;
import com.google.cloud.discoveryengine.v1beta.SampleQuerySetServiceClient;
import java.io.IOException;

public class GetSampleQuerySet {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String sampleQuerySetId = "example-sample-query-set-id";
    getSampleQuerySet(projectId, locationId, sampleQuerySetId);
  }

  public static void getSampleQuerySet(
      String projectId, String locationId, String sampleQuerySetId) throws Exception {
    try (SampleQuerySetServiceClient client = SampleQuerySetServiceClient.create()) {
      String name = SampleQuerySetName.of(projectId, locationId, sampleQuerySetId).toString();

      SampleQuerySet sampleQuerySet = client.getSampleQuerySet(name);

      System.out.println("Retrieved sample query set: " + sampleQuerySet.getName());
      System.out.println("Display name: " + sampleQuerySet.getDisplayName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetSampleQuerySet request failed for sample query set %s in location %s and project %s: %s",
              sampleQuerySetId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END discoveryengine_v1beta_samplequerysetservice_samplequeryset_get]