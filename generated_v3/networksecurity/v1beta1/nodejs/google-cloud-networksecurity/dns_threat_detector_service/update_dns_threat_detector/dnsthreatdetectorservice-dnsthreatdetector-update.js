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

// [START networksecurity_v1beta1_dnsthreatdetectorservice_dnsthreatdetector_update]

const {DnsThreatDetectorServiceClient} = require('@google-cloud/network-security');
const {status} = require('@grpc/grpc-js');

const client = new DnsThreatDetectorServiceClient();

/**
 * Updates an existing DNS threat detector resource.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location of the DNS threat detector resource (for example, 'global').
 * @param {string} dnsThreatDetectorId - The identifier of the DNS threat detector to update.
 */
async function updateDnsThreatDetector(projectId, locationId, dnsThreatDetectorId) {
  try {
    const dnsThreatDetector = {
      name: `projects/${projectId}/locations/${locationId}/dnsThreatDetectors/${dnsThreatDetectorId}`,
      labels: {
        env: 'test',
      },
    };
    const updateMask = {
      paths: ['labels'],
    };

    const request = {
      dnsThreatDetector,
      updateMask,
    };

    const [response] = await client.updateDnsThreatDetector(request);

    console.log(`Updated DNS threat detector: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateDnsThreatDetector request failed for DNS threat detector ${dnsThreatDetectorId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END networksecurity_v1beta1_dnsthreatdetectorservice_dnsthreatdetector_update]

module.exports = { updateDnsThreatDetector };