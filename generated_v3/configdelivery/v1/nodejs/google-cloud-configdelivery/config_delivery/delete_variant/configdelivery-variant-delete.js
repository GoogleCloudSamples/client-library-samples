/**
 * Copyright 2026 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

// [START configdelivery_v1_configdelivery_variant_delete]
'use strict';

const {ConfigDeliveryClient} = require('@google-cloud/configdelivery');

const client = new ConfigDeliveryClient({fallback: true});

/**
 * Deletes a variant from a Config Delivery resource bundle release.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location of the resource bundle.
 * @param {string} resourceBundleId - The caller-chosen ID of the parent ResourceBundle.
 * @param {string} releaseId - The caller-chosen ID of the parent Release.
 * @param {string} variantId - The caller-chosen ID of the Variant to delete.
 */
async function deleteVariant(
  projectId,
  locationId,
  resourceBundleId,
  releaseId,
  variantId,
) {
  try {
    // Forbid version aliases such as 'latest' when deleting specific variants
    if (releaseId === 'latest') {
      throw new Error(
        "Version aliases such as 'latest' are not permitted when deleting variants.",
      );
    }

    // Construct the resource name for the target variant
    const name = `projects/${projectId}/locations/${locationId}/resourceBundles/${resourceBundleId}/releases/${releaseId}/variants/${variantId}`;

    // DeleteVariant is a long-running operation; wait for it to complete
    const [operation] = await client.deleteVariant({name});
    await operation.promise();

    console.log(`Deleted variant: ${variantId}`);
    console.log(`Resource name: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to delete variant ${variantId} (project=${projectId}, location=${locationId}, resourceBundle=${resourceBundleId}, release=${releaseId}): ${err.message}`,
    );
    throw err;
  }
}

module.exports = {deleteVariant};
// [END configdelivery_v1_configdelivery_variant_delete]
