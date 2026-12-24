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

// [START dataplex_v1_catalogservice_aspecttype_create]
'use strict';

const {CatalogServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new CatalogServiceClient();

/**
 * Creates an aspect type in Dataplex Catalog.
 *
 * @param {string} locationId - The Google Cloud region or location (for example, 'us-central1').
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} aspectTypeId - The caller-assigned identifier for the AspectType.
 */
async function createAspectType(locationId, projectId, aspectTypeId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const aspectType = {
      metadataTemplate: {
        name: 'example_template',
        type: 'record',
        recordFields: [
          {
            name: 'example_field',
            type: 'string',
            index: 1,
          },
        ],
      },
    };

    const request = {
      parent,
      aspectTypeId,
      aspectType,
    };

    // Submit long-running operation and wait for completion
    const [operation] = await client.createAspectType(request);
    const [response] = await operation.promise();

    console.log(`Created aspect type: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: aspect type already exists (projectId=${projectId}, locationId=${locationId}, aspectTypeId=${aspectTypeId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument (projectId=${projectId}, locationId=${locationId}, aspectTypeId=${aspectTypeId}): ${err.message}`);
    } else {
      console.error(`error: failed to create aspect type (projectId=${projectId}, locationId=${locationId}, aspectTypeId=${aspectTypeId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createAspectType };
// [END dataplex_v1_catalogservice_aspecttype_create]