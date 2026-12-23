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

package com.google.cloud.devtools.containeranalysis.v1beta1;

// [START containeranalysis_v1beta1_grafeasv1beta1_occurrences_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.devtools.containeranalysis.v1beta1.GrafeasV1Beta1Client;
import io.grafeas.v1beta1.ListOccurrencesRequest;
import io.grafeas.v1beta1.Occurrence;
import java.io.IOException;

public class ListOccurrences {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    listOccurrences(projectId);
  }

  public static void listOccurrences(String projectId) throws Exception {
    String parent = "projects/" + projectId;

    try (GrafeasV1Beta1Client client = GrafeasV1Beta1Client.create()) {
      ListOccurrencesRequest request =
          ListOccurrencesRequest.newBuilder()
              .setParent(parent)
              .setFilter("")
              .build();

      for (Occurrence occurrence : client.listOccurrences(request).iterateAll()) {
        System.out.println("Found occurrence: " + occurrence.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListOccurrences request failed for project " + projectId + ": " + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create GrafeasV1Beta1Client for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END containeranalysis_v1beta1_grafeasv1beta1_occurrences_list]