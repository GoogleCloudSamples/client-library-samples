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

// [START discoveryengine_v1alpha_samplequerysetservice_samplequerysets_list]
import com.google.cloud.discoveryengine.v1alpha.LocationName;
import com.google.cloud.discoveryengine.v1alpha.SampleQuerySet;
import com.google.cloud.discoveryengine.v1alpha.SampleQuerySetServiceClient;
import java.io.IOException;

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

      for (SampleQuerySet sampleQuerySet : client.listSampleQuerySets(parent).iterateAll()) {
        System.out.println("Sample query set name: " + sampleQuerySet.getName());
        System.out.println("Display name: " + sampleQuerySet.getDisplayName());
      }
    }
  }
}
// [END discoveryengine_v1alpha_samplequerysetservice_samplequerysets_list]