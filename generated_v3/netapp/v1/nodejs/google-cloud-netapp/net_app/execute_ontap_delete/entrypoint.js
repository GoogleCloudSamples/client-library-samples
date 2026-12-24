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

const { executeOntapDelete } = require('./netapp-ontapdelete-execute.js');

function stripQuotes(val) {
  if (typeof val === 'string' && val.length >= 2) {
    if ((val.startsWith('"') && val.endsWith('"')) || (val.startsWith("'") && val.endsWith("'"))) {
      return val.slice(1, -1);
    }
  }
  return val;
}

// Support environment variables with optional CLI argument overrides
const locationId = stripQuotes(process.env.LOCATION_ID || process.argv[2]);
const storagePoolId = stripQuotes(process.env.STORAGE_POOL_ID || process.argv[3]);
const ontapResourcePath = stripQuotes(process.env.ONTAP_RESOURCE_PATH || process.argv[4]);
const projectNumber = stripQuotes(process.env.PROJECT_NUMBER || process.argv[5]);

executeOntapDelete(locationId, storagePoolId, ontapResourcePath, projectNumber).catch((err) => {
  console.error(err);
  process.exitCode = 1;
});
