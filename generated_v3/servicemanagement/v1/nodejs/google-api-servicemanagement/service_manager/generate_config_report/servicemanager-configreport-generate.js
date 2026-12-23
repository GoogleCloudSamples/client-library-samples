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

// [START servicemanagement_v1_servicemanager_generate_config_report]

const {ServiceManagerClient, protos} = require('@google-cloud/service-management');
const {status} = require('@grpc/grpc-js');

const client = new ServiceManagerClient();

/**
 * Generates a report comparing two service configurations.
 */
async function generateConfigReport() {
  const serviceName = 'example-service.endpoints.example-project-id.cloud.goog';

  try {
    const oldService = protos.google.api.Service.create({
      name: serviceName,
      title: 'Baseline Service Title',
    });
    const oldConfig = {
      typeUrl: 'type.googleapis.com/google.api.Service',
      type_url: 'type.googleapis.com/google.api.Service',
      value: protos.google.api.Service.encode(oldService).finish(),
    };

    const newService = protos.google.api.Service.create({
      name: serviceName,
      title: 'Updated Service Title',
    });
    const newConfig = {
      typeUrl: 'type.googleapis.com/google.api.Service',
      type_url: 'type.googleapis.com/google.api.Service',
      value: protos.google.api.Service.encode(newService).finish(),
    };

    const request = {
      newConfig,
      oldConfig,
    };

    const [response] = await client.generateConfigReport(request);

    console.log(`Report ID: ${response.id}`);
    console.log(`Service name: ${response.serviceName}`);
    if (response.changeReports) {
      console.log(`Number of change reports: ${response.changeReports.length}`);
    }
  } catch (err) {
    if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Verify that the service configurations are valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: GenerateConfigReport request failed for service ${serviceName}: ${err.message}`
      );
    }
  }
}

// [END servicemanagement_v1_servicemanager_generate_config_report]

module.exports = { generateConfigReport };