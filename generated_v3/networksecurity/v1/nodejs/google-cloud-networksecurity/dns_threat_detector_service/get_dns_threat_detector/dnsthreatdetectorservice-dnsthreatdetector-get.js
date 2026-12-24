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

// [START networksecurity_v1_dnsthreatdetectorservice_dnsthreatdetector_get]

const {DnsThreatDetectorServiceClient} = require('@google-cloud/network-security');
const {status} = require('@grpc/grpc-js');

const client = new DnsThreatDetectorServiceClient();

/**
 * Use the getDnsThreatDetector method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID.
 * @param {string} dnsThreatDetectorId - The identifier of the DNS threat detector.
 */
async function getDnsThreatDetector(projectId, locationId, dnsThreatDetectorId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/dnsThreatDetectors/${dnsThreatDetectorId}`;
    const request = {
      name,
    };

    const [response] = await client.getDnsThreatDetector(request);
    console.log(`DNS Threat Detector: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the DNS threat detector exists and the identifier is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetDnsThreatDetector request failed for DNS threat detector ${dnsThreatDetectorId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END networksecurity_v1_dnsthreatdetectorservice_dnsthreatdetector_get]

module.exports = { getDnsThreatDetector };