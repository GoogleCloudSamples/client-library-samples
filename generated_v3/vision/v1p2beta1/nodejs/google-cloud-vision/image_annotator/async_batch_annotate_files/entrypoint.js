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

const { asyncBatchAnnotateFiles } = require('./imageannotator-asyncbatchannotatefiles.js');

const gcsSourceUri = process.env.GCS_SOURCE_URI;
const gcsDestinationUri = process.env.GCS_DESTINATION_URI;

asyncBatchAnnotateFiles(gcsSourceUri, gcsDestinationUri).catch((err) => {
  console.error(err);
  process.exitCode = 1;
});
