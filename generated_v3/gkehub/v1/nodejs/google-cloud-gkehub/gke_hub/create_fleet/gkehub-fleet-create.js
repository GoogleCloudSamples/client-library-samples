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

// [START gkehub_v1_gkehub_fleet_create]
'use strict';

const {GkeHubClient} = require('@google-cloud/gke-hub');

const client = new GkeHubClient();

/**
 * Creates a Fleet in the specified project and location.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location for the Fleet (for example, 'global').
 */
async function createFleet(projectId, locationId) {
  const parent = `projects/${projectId}/locations/${locationId}`;
  const fleet = {
    displayName: 'Default Fleet',
  };

  const request = {
    parent,
    fleet,
  };

  try {
    // Initiate fleet creation and wait for the long-running operation to complete.
    const [operation] = await client.createFleet(request);
    const [response] = await operation.promise();

    const createTime = response.createTime
      ? new Date(Number(response.createTime.seconds) * 1000).toISOString()
      : 'N/A';
    console.log(`Create Time: ${createTime}`);
    console.log(`Display Name: ${response.displayName}`);
    console.log(`Fleet Name: ${response.name}`);
    console.log(`UID: ${response.uid}`);
  } catch (err) {
    console.error(
      `error: failed to create fleet in project ${projectId}, location ${locationId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { createFleet };
// [END gkehub_v1_gkehub_fleet_create]