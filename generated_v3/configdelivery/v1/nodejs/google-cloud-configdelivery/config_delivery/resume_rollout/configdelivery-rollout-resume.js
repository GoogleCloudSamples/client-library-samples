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

// [START configdelivery_v1_configdelivery_resume_rollout]
'use strict';

const {ConfigDeliveryClient} = require('@google-cloud/configdelivery');

const client = new ConfigDeliveryClient({fallback: true});

/**
 * Resumes a suspended Config Delivery rollout.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location for the FleetPackage and Rollout.
 * @param {string} fleetPackageId - The caller-chosen identifier of the FleetPackage.
 * @param {string} rolloutId - The server-generated identifier of the Rollout to resume.
 */
async function resumeRollout(projectId, locationId, fleetPackageId, rolloutId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/fleetPackages/${fleetPackageId}/rollouts/${rolloutId}`;
    const request = {
      name,
    };

    const [operation] = await client.resumeRollout(request);
    const [response] = await operation.promise();

    console.log(`Resumed rollout: ${response.name}`);
    if (response.createTime && response.createTime.seconds) {
      const created = new Date(Number(response.createTime.seconds) * 1000).toISOString();
      console.log(`Create Time: ${created}`);
    }
    if (response.release) {
      console.log(`Release: ${response.release}`);
    }
    if (response.info && response.info.state) {
      console.log(`State: ${response.info.state}`);
    }
  } catch (err) {
    console.error(
      `error: Failed to resume rollout ${rolloutId} for fleet package ${fleetPackageId} in ${projectId}/${locationId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { resumeRollout };
// [END configdelivery_v1_configdelivery_resume_rollout]