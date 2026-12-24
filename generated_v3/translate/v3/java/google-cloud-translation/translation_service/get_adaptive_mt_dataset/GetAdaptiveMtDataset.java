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

// [START translate_v3_translationservice_adaptivemtdataset_get]
import com.google.cloud.translate.v3.AdaptiveMtDataset;
import com.google.cloud.translate.v3.AdaptiveMtDatasetName;
import com.google.cloud.translate.v3.TranslationServiceClient;
import java.io.IOException;

public class GetAdaptiveMtDataset {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String adaptiveMtDatasetId = "example-adaptive-mt-dataset-id";
    getAdaptiveMtDataset(projectId, locationId, adaptiveMtDatasetId);
  }

  public static void getAdaptiveMtDataset(
      String projectId, String locationId, String adaptiveMtDatasetId) throws IOException {
    // Initialize client that is used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (TranslationServiceClient client = TranslationServiceClient.create()) {
      String name =
          AdaptiveMtDatasetName.of(projectId, locationId, adaptiveMtDatasetId).toString();

      AdaptiveMtDataset response = client.getAdaptiveMtDataset(name);
      System.out.println("Dataset Name: " + response.getName());
      System.out.println("Display Name: " + response.getDisplayName());
      System.out.println("Source Language: " + response.getSourceLanguageCode());
      System.out.println("Target Language: " + response.getTargetLanguageCode());
      System.out.println("Example Count: " + response.getExampleCount());
    }
  }
}
// [END translate_v3_translationservice_adaptivemtdataset_get]