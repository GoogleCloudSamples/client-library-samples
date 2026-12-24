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

// [START vmmigration_v1_vmmigration_imageimport_create]

const {VmMigrationClient} = require('@google-cloud/vmmigration');
const {status} = require('@grpc/grpc-js');

const client = new VmMigrationClient();

/**
 * Use the createImageImport method
 *
 * @param {string} imageImportId - The caller-chosen identifier for the ImageImport resource. Must start with a letter and contain only lowercase letters, digits, and hyphens.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the image import will be created.
 * @param {string} cloudStorageUri - The Cloud Storage URI of the source virtual disk file to import.
 * @param {string} targetProjectId - The ID of the TargetProject resource representing the target Compute Engine project.
 */
async function createImageImport(imageImportId, projectId, locationId, cloudStorageUri, targetProjectId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const imageImport = {
      cloudStorageUri,
      diskImageTargetDefaults: {
        imageName: 'imported-disk-image',
        targetProject: `projects/${projectId}/locations/global/targetProjects/${targetProjectId}`,
      },
    };

    const [operation] = await client.createImageImport({
      parent,
      imageImportId,
      imageImport,
    });
    const [response] = await operation.promise();

    console.log(`Created image import: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the image import ID is unique: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateImageImport request failed for image import ${imageImportId} in project ${projectId} at ${locationId}: ${err.message}`
      );
    }
  }
}

// [END vmmigration_v1_vmmigration_imageimport_create]

module.exports = { createImageImport };