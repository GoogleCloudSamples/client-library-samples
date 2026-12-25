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

// [START generativelanguage_v1beta_cacheservice_cachedcontents_list]

const {CacheServiceClient} = require('@google-ai/generativelanguage');
const {status} = require('@grpc/grpc-js');

const client = new CacheServiceClient();

/**
 * Lists cached contents in CacheService.
 */
async function listCachedContents() {
  const request = {
    pageSize: 10,
  };

  try {
    const [cachedContents] = await client.listCachedContents(request);

    if (!cachedContents || cachedContents.length === 0) {
      console.log('No cached contents found.');
      return;
    }

    for (const cachedContent of cachedContents) {
      console.log(`Name: ${cachedContent.name}`);
      console.log(`Model: ${cachedContent.model}`);
      if (cachedContent.displayName) {
        console.log(`Display Name: ${cachedContent.displayName}`);
      }
    }
  } catch (err) {
    if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Verify that the account has permission to list cached contents: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the request parameters are valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: listCachedContents request failed: ${err.message}`
      );
    }
  }
}

// [END generativelanguage_v1beta_cacheservice_cachedcontents_list]

module.exports = { listCachedContents };