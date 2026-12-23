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

// [START generativelanguage_v1alpha_cacheservice_cachedcontent_get]

const {CacheServiceClient} = require('@google-ai/generativelanguage');
const {status} = require('@grpc/grpc-js');

const client = new CacheServiceClient();

/**
 * Use the getCachedContent method
 *
 * @param {string} cachedContentId - The server-generated ID of the cached content to retrieve. Read this ID from an existing CachedContent resource.
 */
async function getCachedContent(cachedContentId) {
  try {
    const name = `cachedContents/${cachedContentId}`;
    const [cachedContent] = await client.getCachedContent({name});

    console.log(`Retrieved cached content: ${cachedContent.name}`);
    console.log(`Model: ${cachedContent.model}`);
    return cachedContent;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: getCachedContent request failed for cached content ${cachedContentId}: ${err.message}`
      );
    }
  }
}

// [END generativelanguage_v1alpha_cacheservice_cachedcontent_get]

module.exports = { getCachedContent };