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

package com.google.cloud.configdelivery.v1beta;

// [START configdelivery_v1beta_configdelivery_variant_create]
import com.google.cloud.configdelivery.v1beta.ConfigDeliveryClient;
import com.google.cloud.configdelivery.v1beta.ConfigDeliverySettings;
import com.google.cloud.configdelivery.v1beta.Variant;
import java.util.concurrent.TimeUnit;

public class CreateVariant {

  public static void main(String[] args) throws Exception {
    String variantId = "example-variant-id";
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String resourceBundleId = "example-resource-bundle-id";
    String releaseId = "example-release-id";
    createVariant(variantId, projectId, locationId, resourceBundleId, releaseId);
  }

  /** Creates a Variant in the specified Config Delivery Release. */
  public static void createVariant(
      String variantId,
      String projectId,
      String locationId,
      String resourceBundleId,
      String releaseId)
      throws Exception {
    ConfigDeliverySettings settings = ConfigDeliverySettings.newHttpJsonBuilder().build();
    try (ConfigDeliveryClient client = ConfigDeliveryClient.create(settings)) {
      String parent =
          String.format(
              "projects/%s/locations/%s/resourceBundles/%s/releases/%s",
              projectId, locationId, resourceBundleId, releaseId);

      Variant variant =
          Variant.newBuilder()
              .addResources(
                  "apiVersion: v1\n"
                      + "kind: ConfigMap\n"
                      + "metadata:\n"
                      + "  name: example-config\n"
                      + "data:\n"
                      + "  key: value\n")
              .build();

      Variant response =
          client.createVariantAsync(parent, variant, variantId).get(5, TimeUnit.MINUTES);

      System.out.printf("Created variant: %s%n", response.getName());
      if (response.hasCreateTime()) {
        System.out.printf("Create time: %s%n", response.getCreateTime().getSeconds());
      }
    }
  }
}
// [END configdelivery_v1beta_configdelivery_variant_create]