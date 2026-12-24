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

// [START datastream_v1_datastream_connectionprofile_delete]

const {DatastreamClient} = require('@google-cloud/datastream');
const {status} = require('@grpc/grpc-js');

const client = new DatastreamClient();

/**
 * Use the deleteConnectionProfile method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the connection profile is located.
 * @param {string} connectionProfileId - The identifier of the connection profile to delete.
 */
async function deleteConnectionProfile(projectId, locationId, connectionProfileId) {
  try {
    // Construct the fully qualified resource name of the connection profile.
    const name = client.connectionProfilePath(
      projectId,
      locationId,
      connectionProfileId
    );

    // Start the deletion and wait for the long-running operation to complete.
    const [operation] = await client.deleteConnectionProfile({name});
    await operation.promise();

    console.log(`Deleted connection profile: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `Error: Ensure no active streams reference the connection profile before deleting: ${err.message}`
      );
    } else {
      console.error(
        `Error: DeleteConnectionProfile request failed for connection profile ${connectionProfileId} in location ${locationId} of project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END datastream_v1_datastream_connectionprofile_delete]

module.exports = { deleteConnectionProfile };