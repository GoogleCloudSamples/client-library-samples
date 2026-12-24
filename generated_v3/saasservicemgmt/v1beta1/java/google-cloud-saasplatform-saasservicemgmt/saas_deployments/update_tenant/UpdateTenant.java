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

package com.google.cloud.saasservicemgmt.v1beta1;

// [START saasservicemgmt_v1beta1_saasdeployments_tenant_update]
import com.google.cloud.saasplatform.saasservicemgmt.v1beta1.SaasDeploymentsClient;
import com.google.cloud.saasplatform.saasservicemgmt.v1beta1.SaasDeploymentsSettings;
import com.google.cloud.saasplatform.saasservicemgmt.v1beta1.Tenant;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateTenant {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String tenantId = "example-tenant-id";
    updateTenant(projectId, locationId, tenantId);
  }

  /** Updates the labels of an existing SaaS tenant. */
  public static void updateTenant(String projectId, String locationId, String tenantId)
      throws IOException {
    SaasDeploymentsSettings settings = SaasDeploymentsSettings.newHttpJsonBuilder().build();
    try (SaasDeploymentsClient client = SaasDeploymentsClient.create(settings)) {
      Tenant tenant =
          Tenant.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/tenants/%s", projectId, locationId, tenantId))
              .putLabels("status", "active")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("labels").build();

      Tenant response = client.updateTenant(tenant, updateMask);
      System.out.println("Updated tenant: " + response.getName());
    }
  }
}
// [END saasservicemgmt_v1beta1_saasdeployments_tenant_update]