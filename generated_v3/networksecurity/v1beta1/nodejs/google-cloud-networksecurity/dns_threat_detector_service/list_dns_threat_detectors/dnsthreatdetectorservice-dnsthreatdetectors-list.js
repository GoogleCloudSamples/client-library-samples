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

// [START networksecurity_v1beta1_dnsthreatdetectorservice_dnsthreatdetectors_list]

const {DnsThreatDetectorServiceClient} = require('@google-cloud/network-security');
const {status} = require('@grpc/grpc-js');

const client = new DnsThreatDetectorServiceClient();

/**
 * Use the listDnsThreatDetectors method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'global').
 */
async function listDnsThreatDetectors(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [dnsThreatDetectors] = await client.listDnsThreatDetectors(request);
    for (const detector of dnsThreatDetectors) {
      console.log(`DNS Threat Detector: ${detector.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent resource exists and the identifiers are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListDnsThreatDetectors request failed for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END networksecurity_v1beta1_dnsthreatdetectorservice_dnsthreatdetectors_list]

module.exports = { listDnsThreatDetectors };