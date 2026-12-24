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

package com.google.cloud.servicemanagement.v1;

// [START servicemanagement_v1_servicemanager_serviceconfig_get]
import com.google.api.Service;
import com.google.api.servicemanagement.v1.GetServiceConfigRequest;
import com.google.cloud.api.servicemanagement.v1.ServiceManagerClient;
import java.io.IOException;

public class GetServiceConfig {

  public static void main(String[] args) throws IOException {
    String configId = "example-config-id";
    String serviceName = "example.googleapis.com";
    getServiceConfig(configId, serviceName);
  }

  public static void getServiceConfig(String configId, String serviceName) throws IOException {
    try (ServiceManagerClient client = ServiceManagerClient.create()) {
      GetServiceConfigRequest request =
          GetServiceConfigRequest.newBuilder()
              .setServiceName(serviceName)
              .setConfigId(configId)
              .setView(GetServiceConfigRequest.ConfigView.FULL)
              .build();

      Service serviceConfig = client.getServiceConfig(request);
      System.out.println("Config ID: " + serviceConfig.getId());
      System.out.println("Service Name: " + serviceConfig.getName());
      System.out.println("Title: " + serviceConfig.getTitle());
    }
  }
}
// [END servicemanagement_v1_servicemanager_serviceconfig_get]