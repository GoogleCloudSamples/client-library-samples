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

// [START networksecurity_v1_dnsthreatdetectorservice_dnsthreatdetector_create]

const {DnsThreatDetectorServiceClient} = require('@google-cloud/network-security');
const {status} = require('@grpc/grpc-js');

const client = new DnsThreatDetectorServiceClient();

/**
 * Creates a DNS threat detector.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location for the DNS threat detector (for example, 'global').
 * @param {string} dnsThreatDetectorId - The client-specified identifier for the DNS threat detector.
 */
async function createDnsThreatDetector(projectId, locationId, dnsThreatDetectorId) {
  try {
    const dnsThreatDetector = {
      provider: 'INFOBLOX',
    };
    const parent = `projects/${projectId}/locations/${locationId}`;

    const request = {
      parent,
      dnsThreatDetectorId,
      dnsThreatDetector,
    };

    const [response] = await client.createDnsThreatDetector(request);

    console.log(`Created DNS threat detector: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Check that the DNS threat detector ID is unique: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: createDnsThreatDetector request failed for DNS threat detector ${dnsThreatDetectorId} in project ${projectId} and location ${locationId}: ${err.message}`
    );
  }
}

// [END networksecurity_v1_dnsthreatdetectorservice_dnsthreatdetector_create]

module.exports = { createDnsThreatDetector };