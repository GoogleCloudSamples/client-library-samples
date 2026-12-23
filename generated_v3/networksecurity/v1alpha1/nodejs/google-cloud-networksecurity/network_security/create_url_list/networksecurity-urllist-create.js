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

// [START networksecurity_v1alpha1_networksecurity_urllist_create]

const {v1alpha1} = require('@google-cloud/network-security');
const {status} = require('@grpc/grpc-js');

const client = new v1alpha1.NetworkSecurityClient();

/**
 * Creates a UrlList resource.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location or region where the service is located (for example, 'us-central1' or 'global').
 * @param {string} urlListId - Caller-chosen ID for the UrlList resource.
 */
async function createUrlList(projectId, locationId, urlListId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const urlList = {
      values: ['example.com/*'],
      description: 'Example URL list for network security filtering',
    };

    const request = {
      parent,
      urlListId,
      urlList,
    };

    const [operation] = await client.createUrlList(request);
    const [response] = await operation.promise();

    console.log(`Created URL list: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the resource identifier is unique: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the parent project and location exist: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateUrlList request failed for URL list ${urlListId} at location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END networksecurity_v1alpha1_networksecurity_urllist_create]

module.exports = { createUrlList };