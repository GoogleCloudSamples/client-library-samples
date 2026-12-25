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

// [START discoveryengine_v1beta_samplequeryservice_samplequery_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.discoveryengine.v1beta.SampleQuery;
import com.google.cloud.discoveryengine.v1beta.SampleQueryName;
import com.google.cloud.discoveryengine.v1beta.SampleQueryServiceClient;
import java.io.IOException;

public class GetSampleQuery {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String sampleQuerySetId = "example-sample_query_set_id";
    String sampleQueryId = "example-sample_query_id";
    getSampleQuery(projectId, locationId, sampleQuerySetId, sampleQueryId);
  }

  public static void getSampleQuery(
      String projectId, String locationId, String sampleQuerySetId, String sampleQueryId)
      throws Exception {
    try (SampleQueryServiceClient client = SampleQueryServiceClient.create()) {
      String name =
          SampleQueryName.of(projectId, locationId, sampleQuerySetId, sampleQueryId).toString();

      SampleQuery response = client.getSampleQuery(name);
      System.out.println("Sample query retrieved: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetSampleQuery request failed for sample query %s in sample query set %s (location %s, project %s): %s",
              sampleQueryId, sampleQuerySetId, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create client for project %s (location %s): %s",
              projectId, locationId, e.getMessage()));
    }
  }
}
// [END discoveryengine_v1beta_samplequeryservice_samplequery_get]