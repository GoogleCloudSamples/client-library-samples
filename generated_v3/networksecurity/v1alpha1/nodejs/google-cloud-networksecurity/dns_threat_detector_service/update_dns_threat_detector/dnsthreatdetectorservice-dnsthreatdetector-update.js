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

// [START networksecurity_v1alpha1_dnsthreatdetectorservice_dnsthreatdetector_update]

const {DnsThreatDetectorServiceClient} = require('@google-cloud/network-security');
const {status} = require('@grpc/grpc-js');

const client = new DnsThreatDetectorServiceClient();

/**
 * Updates an existing DNS threat detector.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location for the DNS threat detector, such as 'global'.
 * @param {string} dnsThreatDetectorId - The identifier of the DNS threat detector.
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

    const [response] = await client.updateDnsThreatDetector({
      dnsThreatDetector,
      updateMask,
    });

    console.log(`Updated DNS threat detector: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the DNS threat detector exists and the identifier is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateDnsThreatDetector request failed for DNS threat detector ${dnsThreatDetectorId} at location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END networksecurity_v1alpha1_dnsthreatdetectorservice_dnsthreatdetector_update]

module.exports = { updateDnsThreatDetector };