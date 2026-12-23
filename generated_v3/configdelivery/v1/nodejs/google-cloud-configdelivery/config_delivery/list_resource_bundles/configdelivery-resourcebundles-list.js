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

// [START configdelivery_v1_configdelivery_resourcebundles_list]
'use strict';

const {ConfigDeliveryClient} = require('@google-cloud/configdelivery');

const client = new ConfigDeliveryClient({fallback: true});

/**
 * Lists resource bundles in a specified Google Cloud project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, `us-central1`).
 */
async function listResourceBundles(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    // Retrieve the list of resource bundles for the specified parent
    const [resourceBundles] = await client.listResourceBundles(request);

    if (resourceBundles.length === 0) {
      console.log('No resource bundles found.');
      return;
    }

    for (const bundle of resourceBundles) {
      console.log(`Resource bundle: ${bundle.name}`);
    }
  } catch (err) {
    console.error(
      `error: Failed to list resource bundles in project '${projectId}', location '${locationId}': ${err.message}`
    );
    throw err;
  }
}

module.exports = { listResourceBundles };
// [END configdelivery_v1_configdelivery_resourcebundles_list]