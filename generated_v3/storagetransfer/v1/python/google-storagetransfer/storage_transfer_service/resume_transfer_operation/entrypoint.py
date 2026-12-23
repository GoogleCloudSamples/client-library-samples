# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

import os
import sys

from storagetransferservice_transferoperation_resume import resume_transfer_operation

# Support environment variables with optional CLI argument overrides
transfer_operation_id = os.environ.get("TRANSFER_OPERATION_ID") or (sys.argv[1] if len(sys.argv) > 1 else None)
if transfer_operation_id:
    transfer_operation_id = transfer_operation_id.strip("'\"")
if not transfer_operation_id:
    transfer_operation_id = ""


if __name__ == "__main__":
    resume_transfer_operation(transfer_operation_id)

