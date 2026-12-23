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

'use strict';

// [START datastream_v1_datastream_connectionprofile_create]

const {DatastreamClient} = require('@google-cloud/datastream');
const {status} = require('@grpc/grpc-js');

const client = new DatastreamClient();

/**
 * Use the createConnectionProfile method
 *
 * @param {string} connectionProfileId - The caller-assigned unique identifier for the connection profile. Must start with a letter and contain only lowercase letters, numbers, and hyphens.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region for the connection profile.
 */
async function createConnectionProfile(connectionProfileId, projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const connectionProfile = {
      displayName: 'Example BigQuery Connection Profile',
      bigqueryProfile: {},
    };

    const [operation] = await client.createConnectionProfile({
      parent,
      connectionProfileId,
      connectionProfile,
    });

    const [response] = await operation.promise();
    console.log(`Created connection profile: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`Error: Verify that the connection profile ID is unique and does not already exist: ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`Error: Verify that the parent project and location exist and the identifiers are correct: ${err.message}`);
    } else {
      console.error(`Error: CreateConnectionProfile failed for connection profile ${connectionProfileId} in project ${projectId} at location ${locationId}: ${err.message}`);
    }
  }
}

// [END datastream_v1_datastream_connectionprofile_create]

module.exports = { createConnectionProfile };