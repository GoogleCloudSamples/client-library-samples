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

// [START networksecurity_v1_networksecurity_urllist_update]

const {NetworkSecurityClient} = require('@google-cloud/network-security').v1;
const {status} = require('@grpc/grpc-js');

const client = new NetworkSecurityClient();

/**
 * Updates a UrlList resource.
 *
 * @param {string} projectId - The ID of the Google Cloud project.
 * @param {string} locationId - The location of the UrlList resource.
 * @param {string} urlListId - The identifier of the UrlList resource to update.
 */
async function updateUrlList(projectId, locationId, urlListId) {
  try {
    const urlList = {
      name: `projects/${projectId}/locations/${locationId}/urlLists/${urlListId}`,
      description: 'Updated URL list description',
    };
    const updateMask = {
      paths: ['description'],
    };

    const [operation] = await client.updateUrlList({
      urlList,
      updateMask,
    });
    const [response] = await operation.promise();

    console.log(`Updated URL list: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateUrlList request failed for URL list ${urlListId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END networksecurity_v1_networksecurity_urllist_update]

module.exports = { updateUrlList };