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

// [START discoveryengine_v1beta_samplequerysetservice_samplequerysets_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.discoveryengine.v1beta.ListSampleQuerySetsRequest;
import com.google.cloud.discoveryengine.v1beta.LocationName;
import com.google.cloud.discoveryengine.v1beta.SampleQuerySet;
import com.google.cloud.discoveryengine.v1beta.SampleQuerySetServiceClient;

public class ListSampleQuerySets {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    listSampleQuerySets(projectId, locationId);
  }

  public static void listSampleQuerySets(String projectId, String locationId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (SampleQuerySetServiceClient client = SampleQuerySetServiceClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();

      ListSampleQuerySetsRequest request =
          ListSampleQuerySetsRequest.newBuilder().setParent(parent).build();

      for (SampleQuerySet sampleQuerySet : client.listSampleQuerySets(request).iterateAll()) {
        System.out.println("Sample Query Set: " + sampleQuerySet.getName());
        System.out.println("Display Name: " + sampleQuerySet.getDisplayName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListSampleQuerySets request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END discoveryengine_v1beta_samplequerysetservice_samplequerysets_list]