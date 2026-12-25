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

// [START configdelivery_v1beta_configdelivery_release_get]
'use strict';

const {ConfigDeliveryClient} = require('@google-cloud/configdelivery');

const client = new ConfigDeliveryClient({fallback: true});

/**
 * Retrieves a Release from a ResourceBundle in Config Delivery.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region) ID.
 * @param {string} resourceBundleId - The ID of the ResourceBundle containing the release.
 * @param {string} releaseId - The ID of the Release to retrieve.
 */
async function getRelease(projectId, locationId, resourceBundleId, releaseId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/resourceBundles/${resourceBundleId}/releases/${releaseId}`;
    const request = {
      name,
    };

    const [release] = await client.getRelease(request);
    const createTime = release.createTime?.seconds
      ? new Date(Number(release.createTime.seconds) * 1000).toISOString()
      : 'N/A';
    console.log(`Release retrieved: ${release.name}`);
    console.log(`Creation Date: ${createTime}`);
    console.log(`Lifecycle: ${release.lifecycle ?? 'N/A'}`);
    console.log(`Version: ${release.version ?? 'N/A'}`);
  } catch (err) {
    console.error(
      `error: failed to retrieve release ${releaseId} in resource bundle ${resourceBundleId} (project=${projectId}, location=${locationId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { getRelease };
// [END configdelivery_v1beta_configdelivery_release_get]