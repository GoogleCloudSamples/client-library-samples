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

// [START dataform_v1beta1_dataform_teamfolder_create]

const {DataformClient} = require('@google-cloud/dataform');
const {status} = require('@grpc/grpc-js');

const client = new DataformClient();

/**
 * Creates a Dataform team folder.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region (for example, 'us-central1').
 */
async function createTeamFolder(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const teamFolder = {
      displayName: `example-team-folder-${Date.now()}`,
    };

    const request = {
      parent,
      teamFolder,
    };

    const [response] = await client.createTeamFolder(request);
    console.log(`Created team folder: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the resource does not already exist or choose a different identifier: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Verify that the request arguments are valid and display names are unique: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent resource exists and the identifiers are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateTeamFolder failed for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dataform_v1beta1_dataform_teamfolder_create]

module.exports = {createTeamFolder};