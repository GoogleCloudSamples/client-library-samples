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

// [START apihub_v1_apihubdependencies_dependency_create]
'use strict';

const {ApiHubDependenciesClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

/**
 * Creates a dependency between two operations in API Hub.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the API Hub instance resides.
 * @param {string} dependencyId - The client-assigned ID for the dependency, or an empty string to use a server-generated ID.
 * @param {string} consumerOperationName - The resource name of the consumer operation.
 * @param {string} supplierOperationName - The resource name of the supplier operation.
 */
async function createDependency(
  projectId,
  locationId,
  dependencyId,
  consumerOperationName,
  supplierOperationName
) {
  const client = new ApiHubDependenciesClient();

  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    const consumer = {
      operationResourceName: consumerOperationName,
    };
    const supplier = {
      operationResourceName: supplierOperationName,
    };

    const dependency = {
      description: 'Dependency between consumer and supplier operations',
      consumer,
      supplier,
    };

    const request = {
      parent,
      dependency,
    };
    if (dependencyId) {
      request.dependencyId = dependencyId;
    }

    const [response] = await client.createDependency(request);
    console.log(`Resource ID: ${response.name}`);
    if (response.createTime && response.createTime.seconds !== undefined) {
      const createdAt = new Date(Number(response.createTime.seconds) * 1000).toISOString();
      console.log(`Creation Date: ${createdAt}`);
    }
    if (response.description !== undefined) {
      console.log(`Description: ${response.description}`);
    }
    if (response.discoveryMode !== undefined) {
      console.log(`Discovery Mode: ${response.discoveryMode}`);
    }
    if (response.state !== undefined) {
      console.log(`State: ${response.state}`);
    }
  } catch (err) {
    if (
      err.code === status.ALREADY_EXISTS ||
      err.code === status.FAILED_PRECONDITION ||
      err.code === status.INVALID_ARGUMENT ||
      err.code === status.NOT_FOUND
    ) {
      console.error(
        `error: Failed to create dependency (project=${projectId}, location=${locationId}, dependencyId=${dependencyId || 'auto'}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { createDependency };
// [END apihub_v1_apihubdependencies_dependency_create]