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

// [START configdelivery_v1beta_configdelivery_variant_update]
import com.google.cloud.configdelivery.v1beta.ConfigDeliveryClient;
import com.google.cloud.configdelivery.v1beta.ConfigDeliverySettings;
import com.google.cloud.configdelivery.v1beta.Variant;
import com.google.protobuf.FieldMask;
import java.time.Instant;
import java.util.concurrent.TimeUnit;

public class UpdateVariant {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "us-central1";
    String resourceBundleId = "example-resource_bundle_id";
    String releaseId = "example-release_id";
    String variantId = "example-variant_id";
    updateVariant(projectId, locationId, resourceBundleId, releaseId, variantId);
  }

  /** Updates the labels of an existing Config Delivery variant. */
  public static void updateVariant(
      String projectId,
      String locationId,
      String resourceBundleId,
      String releaseId,
      String variantId)
      throws Exception {
    ConfigDeliverySettings settings = ConfigDeliverySettings.newHttpJsonBuilder().build();
    try (ConfigDeliveryClient client = ConfigDeliveryClient.create(settings)) {
      Variant variant =
          Variant.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/resourceBundles/%s/releases/%s/variants/%s",
                      projectId, locationId, resourceBundleId, releaseId, variantId))
              .putLabels("env", "updated")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("labels").build();

      Variant response = client.updateVariantAsync(variant, updateMask).get(5, TimeUnit.MINUTES);
      System.out.println("Updated variant: " + response.getName());
      if (response.hasCreateTime()) {
        System.out.println(
            "Create time: "
                + Instant.ofEpochSecond(
                    response.getCreateTime().getSeconds(), response.getCreateTime().getNanos()));
      }
      System.out.println("Labels: " + response.getLabelsMap());
    }
  }
}
// [END configdelivery_v1beta_configdelivery_variant_update]