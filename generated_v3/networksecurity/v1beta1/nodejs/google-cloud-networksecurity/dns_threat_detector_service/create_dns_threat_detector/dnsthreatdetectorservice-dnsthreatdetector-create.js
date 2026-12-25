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

// [START networksecurity_v1beta1_dnsthreatdetectorservice_dnsthreatdetector_create]

const {DnsThreatDetectorServiceClient} = require('@google-cloud/network-security');
const {status} = require('@grpc/grpc-js');

const client = new DnsThreatDetectorServiceClient();

/**
 * Creates a DNS threat detector in the specified project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, global).
 * @param {string} dnsThreatDetectorId - The caller-specified identifier for the DNS threat detector.
 */
async function createDnsThreatDetector(projectId, locationId, dnsThreatDetectorId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const dnsThreatDetector = {
      provider: 'INFOBLOX',
    };

    const [response] = await client.createDnsThreatDetector({
      parent,
      dnsThreatDetectorId,
      dnsThreatDetector,
    });

    console.log(`Created DNS threat detector: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the identifier is unique or specify an unused resource identifier: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateDnsThreatDetector request failed for DNS threat detector ${dnsThreatDetectorId} at location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END networksecurity_v1beta1_dnsthreatdetectorservice_dnsthreatdetector_create]

module.exports = { createDnsThreatDetector };