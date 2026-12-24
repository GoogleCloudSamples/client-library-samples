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

// [START webrisk_v1_webriskservice_hashes_search]

const {WebRiskServiceClient} = require('@google-cloud/web-risk');
const {status} = require('@grpc/grpc-js');

const client = new WebRiskServiceClient();

/**
 * Use the searchHashes method
 *
 * @param {string} hashPrefix - A hash prefix, consisting of the most significant 4-32 bytes of a SHA256 hash.
 */
async function searchHashes(hashPrefix) {
  try {
    const threatTypes = ['MALWARE', 'SOCIAL_ENGINEERING'];

    const request = {
      hashPrefix: Buffer.from(hashPrefix),
      threatTypes,
    };

    const [response] = await client.searchHashes(request);

    if (response.threats && response.threats.length > 0) {
      for (const threat of response.threats) {
        console.log(`Threat found matching types: ${threat.threatTypes.join(', ')}`);
      }
    } else {
      console.log('No matching threats found for the given hash prefix.');
    }
  } catch (err) {
    if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Verify that the hash prefix length is between 4 and 32 bytes: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: SearchHashes request failed for hash prefix ${hashPrefix}: ${err.message}`
    );
  }
}

// [END webrisk_v1_webriskservice_hashes_search]

module.exports = { searchHashes };