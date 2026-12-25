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

// [START translate_v3_translationservice_adaptivemtfile_delete]
import com.google.cloud.translate.v3.AdaptiveMtFileName;
import com.google.cloud.translate.v3.TranslationServiceClient;

public class DeleteAdaptiveMtFile {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String adaptiveMtDatasetId = "example-adaptive-mt-dataset-id";
    String adaptiveMtFileId = "example-adaptive-mt-file-id";
    deleteAdaptiveMtFile(projectId, locationId, adaptiveMtDatasetId, adaptiveMtFileId);
  }

  public static void deleteAdaptiveMtFile(
      String projectId, String locationId, String adaptiveMtDatasetId, String adaptiveMtFileId)
      throws Exception {
    try (TranslationServiceClient client = TranslationServiceClient.create()) {
      String name =
          AdaptiveMtFileName.of(projectId, locationId, adaptiveMtDatasetId, adaptiveMtFileId)
              .toString();
      client.deleteAdaptiveMtFile(name);
      System.out.println("Deleted Adaptive MT file: " + name);
    }
  }
}
// [END translate_v3_translationservice_adaptivemtfile_delete]