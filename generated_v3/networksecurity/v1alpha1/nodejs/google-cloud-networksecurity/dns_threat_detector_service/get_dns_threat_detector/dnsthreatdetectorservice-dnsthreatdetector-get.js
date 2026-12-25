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

// [START networksecurity_v1alpha1_dnsthreatdetectorservice_dnsthreatdetector_get]

const {DnsThreatDetectorServiceClient} = require('@google-cloud/network-security');
const {status} = require('@grpc/grpc-js');

const client = new DnsThreatDetectorServiceClient();

/**
 * Retrieves the details of a specified DNS threat detector.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location for the DNS threat detector (for example, global).
 * @param {string} dnsThreatDetectorId - The identifier of the DNS threat detector to retrieve.
 */
async function getDnsThreatDetector(projectId, locationId, dnsThreatDetectorId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/dnsThreatDetectors/${dnsThreatDetectorId}`;

    const [response] = await client.getDnsThreatDetector({name});

    console.log(`DNS Threat Detector name: ${response.name}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetDnsThreatDetector request failed for DNS threat detector ${dnsThreatDetectorId} in location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END networksecurity_v1alpha1_dnsthreatdetectorservice_dnsthreatdetector_get]

module.exports = { getDnsThreatDetector };