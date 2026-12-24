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

// [START generativelanguage_v1alpha_cacheservice_cachedcontent_update]

const {CacheServiceClient} = require('@google-ai/generativelanguage');
const {status} = require('@grpc/grpc-js');

const client = new CacheServiceClient();

/**
 * Updates the expiration time of an existing cached content resource.
 *
 * @param {string} cachedContentId - The server-generated ID of the cached content to update.
 */
async function updateCachedContent(cachedContentId) {
  try {
    const cachedContent = {
      name: `cachedContents/${cachedContentId}`,
      ttl: {
        seconds: 300,
      },
    };
    const updateMask = {
      paths: ['ttl'],
    };

    const [response] = await client.updateCachedContent({
      cachedContent,
      updateMask,
    });

    console.log(`Updated cached content: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: UpdateCachedContent request failed for cached content ${cachedContentId}: ${err.message}`
    );
  }
}

// [END generativelanguage_v1alpha_cacheservice_cachedcontent_update]

module.exports = {updateCachedContent};