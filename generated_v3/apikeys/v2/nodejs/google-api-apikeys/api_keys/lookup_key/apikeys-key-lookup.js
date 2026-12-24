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

// [START apikeys_v2_apikeys_lookup_key]

const {ApiKeysClient} = require('@google-cloud/apikeys');
const {status} = require('@grpc/grpc-js');

const client = new ApiKeysClient();

/**
 * Use the lookupKey method
 *
 * @param {string} keyString - Required. The server-generated key string of the API key to look up.
 */
async function lookupKey(keyString) {
  try {
    const request = {
      keyString,
    };

    const [response] = await client.lookupKey(request);
    console.log(`API key name: ${response.name}`);
    console.log(`Parent: ${response.parent}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the API key exists and the key string is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: lookupKey request failed for key string ${keyString}: ${err.message}`
      );
    }
  }
}

// [END apikeys_v2_apikeys_lookup_key]

module.exports = { lookupKey };