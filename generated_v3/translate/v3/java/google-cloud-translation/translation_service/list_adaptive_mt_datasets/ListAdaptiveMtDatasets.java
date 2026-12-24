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

package com.google.cloud.translate.v3;

// [START translate_v3_translationservice_adaptivemtdatasets_list]
import com.google.cloud.translate.v3.AdaptiveMtDataset;
import com.google.cloud.translate.v3.ListAdaptiveMtDatasetsRequest;
import com.google.cloud.translate.v3.TranslationServiceClient;
import java.io.IOException;

public class ListAdaptiveMtDatasets {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    listAdaptiveMtDatasets(projectId, locationId);
  }

  public static void listAdaptiveMtDatasets(String projectId, String locationId) throws Exception {
    try (TranslationServiceClient client = TranslationServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      ListAdaptiveMtDatasetsRequest request =
          ListAdaptiveMtDatasetsRequest.newBuilder().setParent(parent).build();

      for (AdaptiveMtDataset dataset : client.listAdaptiveMtDatasets(request).iterateAll()) {
        System.out.printf("Dataset: %s%n", dataset.getName());
        System.out.printf("Display name: %s%n", dataset.getDisplayName());
        System.out.printf("Source language: %s%n", dataset.getSourceLanguageCode());
        System.out.printf("Target language: %s%n", dataset.getTargetLanguageCode());
      }
    }
  }
}
// [END translate_v3_translationservice_adaptivemtdatasets_list]