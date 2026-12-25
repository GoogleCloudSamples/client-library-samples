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

from agentservice_appversion_get import get_app_version

def _read_param(env_name: str, arg_index: int) -> str:
    value = os.environ.get(env_name) or (
        sys.argv[arg_index] if len(sys.argv) > arg_index else ""
    )
    return value.strip("'\"")


if __name__ == "__main__":
    get_app_version(
        _read_param("PROJECT_ID", 1),
        _read_param("LOCATION_ID", 2),
        _read_param("APP_ID", 3),
        _read_param("VERSION_ID", 4),
    )

