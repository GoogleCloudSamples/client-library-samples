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

// [START configdelivery_v1alpha_configdelivery_resourcebundles_list]
'use strict';

const {ConfigDeliveryClient} = require('@google-cloud/configdelivery').v1alpha;
const {status} = require('@grpc/grpc-js');

const client = new ConfigDeliveryClient({fallback: true});

/**
 * Lists resource bundles in a specified Google Cloud project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location.
 */
async function listResourceBundles(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    const [resourceBundles] = await client.listResourceBundles({
      parent,
    });

    console.log(`Resource bundles in ${parent}:`);
    for (const bundle of resourceBundles) {
      console.log(`- ${bundle.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Resource location not found for project=${projectId}, location=${locationId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied accessing resource bundles for project=${projectId}, location=${locationId}: ${err.message}`);
    } else {
      console.error(`error: API operation failed for project=${projectId}, location=${locationId} with code ${err.code}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listResourceBundles };
// [END configdelivery_v1alpha_configdelivery_resourcebundles_list]