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

// [START servicemanagement_v1_servicemanager_generate_config_report]
import com.google.api.ConfigChange;
import com.google.api.Service;
import com.google.api.gax.rpc.ApiException;
import com.google.api.servicemanagement.v1.ChangeReport;
import com.google.api.servicemanagement.v1.GenerateConfigReportResponse;
import com.google.cloud.api.servicemanagement.v1.ServiceManagerClient;
import com.google.protobuf.Any;
import java.io.IOException;

public class GenerateConfigReport {

  public static void main(String[] args) throws IOException {
    generateConfigReport();
  }

  public static void generateConfigReport() throws IOException {
    try (ServiceManagerClient client = ServiceManagerClient.create()) {
      Any oldConfig =
          Any.pack(
              Service.newBuilder()
                  .setName("example-service.appspot.com")
                  .setTitle("Example Service Baseline")
                  .build());
      Any newConfig =
          Any.pack(
              Service.newBuilder()
                  .setName("example-service.appspot.com")
                  .setTitle("Example Service Updated")
                  .build());

      GenerateConfigReportResponse response = client.generateConfigReport(newConfig, oldConfig);

      System.out.println("Generated config report for service: " + response.getServiceName());
      for (ChangeReport report : response.getChangeReportsList()) {
        for (ConfigChange change : report.getConfigChangesList()) {
          System.out.println(
              "Element: "
                  + change.getElement()
                  + ", Change type: "
                  + change.getChangeType()
                  + ", Old value: "
                  + change.getOldValue()
                  + ", New value: "
                  + change.getNewValue());
        }
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: GenerateConfigReport request failed for service example-service.appspot.com: "
              + e.getMessage());
    }
  }
}
// [END servicemanagement_v1_servicemanager_generate_config_report]