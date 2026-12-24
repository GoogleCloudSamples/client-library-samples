// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

import (
	"context"
	"log"
	"os"
	"strings"
)

func main() {
	ctx := context.Background()
	w := os.Stdout

	// Support environment variables with optional CLI argument overrides
	projectID := os.Getenv("PROJECT_ID")
	if projectID == "" && len(os.Args) > 1 {
		projectID = os.Args[1]
	}
	projectID = strings.Trim(projectID, "\"'")
	locationID := os.Getenv("LOCATION_ID")
	if locationID == "" && len(os.Args) > 2 {
		locationID = os.Args[2]
	}
	locationID = strings.Trim(locationID, "\"'")
	clusterID := os.Getenv("CLUSTER_ID")
	if clusterID == "" && len(os.Args) > 3 {
		clusterID = os.Args[3]
	}
	clusterID = strings.Trim(clusterID, "\"'")
	instanceID := os.Getenv("INSTANCE_ID")
	if instanceID == "" && len(os.Args) > 4 {
		instanceID = os.Args[4]
	}
	instanceID = strings.Trim(instanceID, "\"'")
	password := os.Getenv("PASSWORD")
	if password == "" && len(os.Args) > 5 {
		password = os.Args[5]
	}
	password = strings.Trim(password, "\"'")
	user := os.Getenv("USER")
	if user == "" && len(os.Args) > 6 {
		user = os.Args[6]
	}
	user = strings.Trim(user, "\"'")
	database := os.Getenv("DATABASE")
	if database == "" && len(os.Args) > 7 {
		database = os.Args[7]
	}
	database = strings.Trim(database, "\"'")
	sqlStatement := os.Getenv("SQL_STATEMENT")
	if sqlStatement == "" && len(os.Args) > 8 {
		sqlStatement = os.Args[8]
	}
	sqlStatement = strings.Trim(sqlStatement, "\"'")

	if err := executeSql(ctx, w, projectID, locationID, clusterID, instanceID, password, user, database, sqlStatement); err != nil {
		log.Fatalf("executeSql failed: %v", err)
	}
}
