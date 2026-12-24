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

// [START configdelivery_v1beta_configdelivery_resourcebundle_delete]
'use strict';

const {ConfigDeliveryClient} = require('@google-cloud/configdelivery');

const client = new ConfigDeliveryClient({fallback: true});

/**
 * Deletes a ResourceBundle in the specified project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'us-central1').
 * @param {string} resourceBundleId - The ID of the ResourceBundle to delete.
 */
async function deleteResourceBundle(projectId, locationId, resourceBundleId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/resourceBundles/${resourceBundleId}`;

    const [operation] = await client.deleteResourceBundle({name});
    await operation.promise();

    console.log(`ResourceBundle deleted: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to delete ResourceBundle ${resourceBundleId} in project ${projectId} location ${locationId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { deleteResourceBundle };
// [END configdelivery_v1beta_configdelivery_resourcebundle_delete]