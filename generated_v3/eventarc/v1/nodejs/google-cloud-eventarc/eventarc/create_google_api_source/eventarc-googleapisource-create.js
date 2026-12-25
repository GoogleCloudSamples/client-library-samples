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

// [START eventarc_v1_eventarc_googleapisource_create]
'use strict';

const {EventarcClient} = require('@google-cloud/eventarc');

const client = new EventarcClient();

/**
 * Creates a Google API source in Eventarc.
 *
 * @param {string} googleApiSourceId - The identifier for the GoogleApiSource.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location (for example, 'us-central1').
 * @param {string} messageBusId - The ID of the MessageBus destination.
 */
async function createGoogleApiSource(googleApiSourceId, projectId, locationId, messageBusId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const googleApiSource = {
      destination: `projects/${projectId}/locations/${locationId}/messageBuses/${messageBusId}`,
    };

    const [operation] = await client.createGoogleApiSource({
      parent,
      googleApiSource,
      googleApiSourceId,
    });

    const [response] = await operation.promise();
    console.log(`Created Google API source: ${response.name}`);
    console.log(`Destination: ${response.destination}`);
  } catch (err) {
    console.error(
      `error: failed to create Google API source ${googleApiSourceId} in project ${projectId}, location ${locationId} with message bus ${messageBusId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { createGoogleApiSource };
// [END eventarc_v1_eventarc_googleapisource_create]