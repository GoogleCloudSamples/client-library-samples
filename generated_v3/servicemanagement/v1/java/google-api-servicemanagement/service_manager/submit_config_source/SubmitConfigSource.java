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

package com.google.cloud.api.servicemanagement.v1;

// [START servicemanagement_v1_servicemanager_submit_config_source]
import com.google.api.gax.rpc.ApiException;
import com.google.api.servicemanagement.v1.ConfigFile;
import com.google.api.servicemanagement.v1.ConfigSource;
import com.google.api.servicemanagement.v1.SubmitConfigSourceRequest;
import com.google.api.servicemanagement.v1.SubmitConfigSourceResponse;
import com.google.cloud.api.servicemanagement.v1.ServiceManagerClient;
import com.google.protobuf.ByteString;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class SubmitConfigSource {

  public static void main(String[] args) throws Exception {
    String serviceName = "example-service_name";
    submitConfigSource(serviceName);
  }

  public static void submitConfigSource(String serviceName) throws Exception {
    try (ServiceManagerClient client = ServiceManagerClient.create()) {
      String openApiYaml =
          "swagger: '2.0'\n"
              + "info:\n"
              + "  title: Example Service\n"
              + "  version: 1.0.0\n"
              + "host: " + serviceName + "\n"
              + "paths: {}\n";

      ConfigFile configFile =
          ConfigFile.newBuilder()
              .setFilePath("openapi.yaml")
              .setFileType(ConfigFile.FileType.OPEN_API_YAML)
              .setFileContents(ByteString.copyFromUtf8(openApiYaml))
              .build();

      ConfigSource configSource =
          ConfigSource.newBuilder()
              .addFiles(configFile)
              .build();

      SubmitConfigSourceRequest request =
          SubmitConfigSourceRequest.newBuilder()
              .setServiceName(serviceName)
              .setConfigSource(configSource)
              .build();

      SubmitConfigSourceResponse response = client.submitConfigSourceAsync(request).get();
      System.out.println(
          "Successfully submitted configuration source. Config ID: "
              + response.getServiceConfig().getId());
    } catch (ApiException e) {
      System.err.println(
          "Error: SubmitConfigSource request failed for service "
              + serviceName
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: SubmitConfigSource operation failed for service "
              + serviceName
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: SubmitConfigSource operation was interrupted for service "
              + serviceName
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    }
  }
}
// [END servicemanagement_v1_servicemanager_submit_config_source]