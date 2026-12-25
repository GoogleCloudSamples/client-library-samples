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

package com.google.cloud.configdelivery.v1;

// [START configdelivery_v1_configdelivery_variant_delete]
import com.google.cloud.configdelivery.v1.ConfigDeliveryClient;
import com.google.cloud.configdelivery.v1.ConfigDeliverySettings;
import com.google.cloud.configdelivery.v1.VariantName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteVariant {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String resourceBundleId = "example-resource_bundle_id";
    String releaseId = "example-release_id";
    String variantId = "example-variant_id";
    deleteVariant(projectId, locationId, resourceBundleId, releaseId, variantId);
  }

  /** Deletes a Config Delivery variant in the specified release. */
  public static void deleteVariant(
      String projectId,
      String locationId,
      String resourceBundleId,
      String releaseId,
      String variantId)
      throws Exception {
    ConfigDeliverySettings settings = ConfigDeliverySettings.newHttpJsonBuilder().build();
    try (ConfigDeliveryClient client = ConfigDeliveryClient.create(settings)) {
      String name =
          VariantName.of(projectId, locationId, resourceBundleId, releaseId, variantId).toString();

      client.deleteVariantAsync(name).get(5, TimeUnit.MINUTES);
      System.out.println("Variant deleted successfully: " + name);
    }
  }
}
// [END configdelivery_v1_configdelivery_variant_delete]