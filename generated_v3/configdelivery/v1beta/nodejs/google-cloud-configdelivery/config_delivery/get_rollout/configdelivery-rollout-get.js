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

// [START configdelivery_v1beta_configdelivery_rollout_get]
'use strict';

const {ConfigDeliveryClient} = require('@google-cloud/configdelivery').v1beta;

const client = new ConfigDeliveryClient({fallback: true});

/**
 * Retrieves details of a rollout for a fleet package.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location for the FleetPackage and Rollout.
 * @param {string} fleetPackageId - The identifier of the FleetPackage.
 * @param {string} rolloutId - The identifier of the Rollout.
 */
async function getRollout(projectId, locationId, fleetPackageId, rolloutId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/fleetPackages/${fleetPackageId}/rollouts/${rolloutId}`;

    const [rollout] = await client.getRollout({name});

    console.log(`Rollout retrieved: ${rollout.name}`);
    if (rollout.createTime && rollout.createTime.seconds) {
      const created = new Date(Number(rollout.createTime.seconds) * 1000).toISOString();
      console.log(`Creation Date: ${created}`);
    }
    if (rollout.release) {
      console.log(`Release: ${rollout.release}`);
    }
    if (rollout.info && rollout.info.state) {
      console.log(`State: ${rollout.info.state}`);
    }
  } catch (err) {
    console.error(
      `error: failed to retrieve rollout ${rolloutId} in project ${projectId}, location ${locationId}, fleetPackage ${fleetPackageId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = {getRollout};
// [END configdelivery_v1beta_configdelivery_rollout_get]