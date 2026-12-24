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

// [START configdelivery_v1_configdelivery_abort_rollout]
'use strict';

const {ConfigDeliveryClient} = require('@google-cloud/configdelivery');

const client = new ConfigDeliveryClient({fallback: true});

/**
 * Aborts an active Config Delivery rollout and waits for the operation to complete.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID.
 * @param {string} fleetPackageId - The identifier of the FleetPackage managing the rollout.
 * @param {string} rolloutId - The identifier of the Rollout to abort.
 */
async function abortRollout(projectId, locationId, fleetPackageId, rolloutId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/fleetPackages/${fleetPackageId}/rollouts/${rolloutId}`;

    // Initiates the abort operation on the target rollout.
    const [operation] = await client.abortRollout({
      name,
    });

    // Waits for the long-running operation to complete.
    const [response] = await operation.promise();
    console.log(`Rollout ID: ${response.name}`);
    if (response.createTime && response.createTime.seconds) {
      const createDate = new Date(
        Number(response.createTime.seconds) * 1000
      ).toISOString();
      console.log(`Creation Date: ${createDate}`);
    }
    if (response.release) {
      console.log(`Release: ${response.release}`);
    }
    if (response.info && response.info.state) {
      console.log(`State: ${response.info.state}`);
    }
  } catch (err) {
    console.error(
      `error: Failed to abort rollout ${rolloutId} in fleet package ${fleetPackageId} (project: ${projectId}, location: ${locationId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { abortRollout };
// [END configdelivery_v1_configdelivery_abort_rollout]