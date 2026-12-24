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

package com.google.cloud.networkservices.v1;

// [START networkservices_v1_networkservices_wasmpluginversion_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.networkservices.v1.NetworkServicesClient;
import com.google.cloud.networkservices.v1.WasmPluginVersion;

public class GetWasmPluginVersion {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String wasmPluginId = "example-wasm-plugin-id";
    String locationId = "global";
    String wasmPluginVersionId = "example-wasm-plugin-version-id";
    getWasmPluginVersion(projectId, wasmPluginId, locationId, wasmPluginVersionId);
  }

  public static void getWasmPluginVersion(
      String projectId, String wasmPluginId, String locationId, String wasmPluginVersionId)
      throws Exception {
    try (NetworkServicesClient client = NetworkServicesClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/wasmPlugins/%s/versions/%s",
              projectId, locationId, wasmPluginId, wasmPluginVersionId);

      WasmPluginVersion response = client.getWasmPluginVersion(name);
      System.out.println("Retrieved WasmPluginVersion: " + response.getName());
      System.out.println("Image URI: " + response.getImageUri());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetWasmPluginVersion request failed for wasm plugin version %s in wasm plugin %s, location %s, project %s: %s",
              wasmPluginVersionId, wasmPluginId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END networkservices_v1_networkservices_wasmpluginversion_get]