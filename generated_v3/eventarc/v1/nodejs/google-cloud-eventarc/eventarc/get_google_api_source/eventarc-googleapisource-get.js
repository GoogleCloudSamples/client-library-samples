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

// [START eventarc_v1_eventarc_googleapisource_get]
'use strict';

const {EventarcClient} = require('@google-cloud/eventarc');
const {status} = require('@grpc/grpc-js');

const client = new EventarcClient();

/**
 * Use the getGoogleApiSource method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location.
 * @param {string} googleApiSourceId - The identifier of the GoogleApiSource. Caller-chosen upon creation, matching ^[a-z]([a-z0-9-]{0,61}[a-z0-9])?$.
 */
async function getGoogleApiSource(projectId, locationId, googleApiSourceId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/googleApiSources/${googleApiSourceId}`;

    const [response] = await client.getGoogleApiSource({name});

    console.log(`GoogleApiSource name: ${response.name}`);
    console.log(`Destination: ${response.destination}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: GoogleApiSource not found (projectId=${projectId}, locationId=${locationId}, googleApiSourceId=${googleApiSourceId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: permission denied for GoogleApiSource (projectId=${projectId}, locationId=${locationId}, googleApiSourceId=${googleApiSourceId}): ${err.message}`
      );
    } else {
      console.error(
        `error: failed to retrieve GoogleApiSource (projectId=${projectId}, locationId=${locationId}, googleApiSourceId=${googleApiSourceId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { getGoogleApiSource };
// [END eventarc_v1_eventarc_googleapisource_get]