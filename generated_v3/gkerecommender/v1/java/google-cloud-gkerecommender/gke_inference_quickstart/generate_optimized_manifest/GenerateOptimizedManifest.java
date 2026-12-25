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

package com.google.cloud.gkerecommender.v1;

// [START gkerecommender_v1_gkeinferencequickstart_generate_optimized_manifest]
import com.google.cloud.gkerecommender.v1.GenerateOptimizedManifestRequest;
import com.google.cloud.gkerecommender.v1.GenerateOptimizedManifestResponse;
import com.google.cloud.gkerecommender.v1.GkeInferenceQuickstartClient;
import com.google.cloud.gkerecommender.v1.ModelServerInfo;
import java.io.IOException;

public class GenerateOptimizedManifest {

  public static void main(String[] args) throws IOException {
    // Specify a supported accelerator type compatible with the model and model server
    String acceleratorType = "nvidia-h100-80gb";
    generateOptimizedManifest(acceleratorType);
  }

  public static void generateOptimizedManifest(String acceleratorType) throws IOException {
    // Initialize the client with Application Default Credentials
    try (GkeInferenceQuickstartClient client = GkeInferenceQuickstartClient.create()) {
      ModelServerInfo modelServerInfo =
          ModelServerInfo.newBuilder()
              .setModel("meta-llama/Meta-Llama-3-8B")
              .setModelServer("vllm")
              .build();

      GenerateOptimizedManifestRequest request =
          GenerateOptimizedManifestRequest.newBuilder()
              .setModelServerInfo(modelServerInfo)
              .setAcceleratorType(acceleratorType)
              .build();

      GenerateOptimizedManifestResponse response = client.generateOptimizedManifest(request);
      System.out.println("Manifest generated successfully:\n" + response);
    }
  }
}
// [END gkerecommender_v1_gkeinferencequickstart_generate_optimized_manifest]