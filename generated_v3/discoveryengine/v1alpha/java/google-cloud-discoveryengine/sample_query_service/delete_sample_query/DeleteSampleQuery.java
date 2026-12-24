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

package com.google.cloud.discoveryengine.v1alpha;

// [START discoveryengine_v1alpha_samplequeryservice_samplequery_delete]
import com.google.cloud.discoveryengine.v1alpha.SampleQueryName;
import com.google.cloud.discoveryengine.v1alpha.SampleQueryServiceClient;

public class DeleteSampleQuery {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String sampleQuerySetId = "example-query-set-id";
    String sampleQueryId = "example-query-id";
    deleteSampleQuery(projectId, locationId, sampleQuerySetId, sampleQueryId);
  }

  /** Deletes a sample query from a sample query set. */
  public static void deleteSampleQuery(
      String projectId, String locationId, String sampleQuerySetId, String sampleQueryId)
      throws Exception {
    try (SampleQueryServiceClient client = SampleQueryServiceClient.create()) {
      String name =
          SampleQueryName.of(projectId, locationId, sampleQuerySetId, sampleQueryId).toString();

      client.deleteSampleQuery(name);
      System.out.printf("Deleted sample query: %s%n", name);
    }
  }
}
// [END discoveryengine_v1alpha_samplequeryservice_samplequery_delete]